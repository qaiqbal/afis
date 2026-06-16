// 
// Decompiled by Procyon v0.5.36
// 

package alltrix.afis;

import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.log4j.Appender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;

public class BatchPreProcessor implements Runnable {
	Thread thread;
	String inDir;
	String outDir;
	String problemDir;
	String logDir;
	String serverName;
	boolean stop;
	SimpleDateFormat sdf;
	SimpleDateFormat timeStamp;
	static Log log;
	static Log baLog;
	ServerSocket sock;
	StringBuilder good;
	StringBuilder bad;
	static /* synthetic */ Class class$0;

	static {
		Class class$0;
		if ((class$0 = BatchPreProcessor.class$0) == null) {
			try {
				class$0 = (BatchPreProcessor.class$0 = Class.forName("alltrix.afis.BatchPreProcessor"));
			} catch (ClassNotFoundException ex) {
				throw new NoClassDefFoundError(ex.getMessage());
			}
		}
		BatchPreProcessor.log = LogFactory.getLog(class$0);
		BatchPreProcessor.baLog = LogFactory.getLog("BatchAudit");
	}

	public BatchPreProcessor() {
		stop = false;
	}

	public void init(String monitorDir, String outDir, String probDir, String logDir, String serverName) {
		inDir = monitorDir;
		this.outDir = outDir;
		problemDir = probDir;
		this.logDir = logDir;
		this.serverName = serverName;
		sdf = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
		timeStamp = new SimpleDateFormat("yyMMdd-HHmmss.SSS");
		MyBatchShutdown2 sh = new MyBatchShutdown2(this);
		Runtime.getRuntime().addShutdownHook(sh);
		try {
			sock = new ServerSocket(18089);
			BatchPreProcessor.log.info("bind to socket 18089, success");
			(thread = new Thread(this)).start();
		} catch (IOException e) {
			BatchPreProcessor.log
					.error("cannot bind to port 18089, another instance of batch processor is running, shutting down");
		}
	}

	public void run() {
		BatchPreProcessor.log.info("start processing incomig batch files from [" + inDir + "]");
		while (!stop) {
			try {
				processDir();
				Thread.sleep(300000L);
			} catch (Exception ex) {
			}
		}
		BatchPreProcessor.log.info("Batch Processor stopped");
		try {
			sock.close();
		} catch (Exception e) {
			BatchPreProcessor.log.error("Error stopping socket", (Throwable) e);
		}
	}

	public void processDir() {
		File src_dir = new File(inDir);
		File[] files = src_dir.listFiles();
		Arrays.sort(files, new FileDateComparator());
		File archive_dir = new File(outDir);
		File probDir = null;
		Date now = new Date();
		long nowMilli = now.getTime();
		if (problemDir != null) {
			probDir = new File(problemDir);
		}
		BatchPreProcessor.baLog.info("number of files to process " + files.length);
		for (int j = 0; j < files.length; ++j) {
			if (!files[j].isDirectory() && !files[j].isHidden()) {
				BatchPreProcessor.baLog.info("process file " + files[j].getName() + " last modified "
						+ sdf.format(new Date(files[j].lastModified())));
				if (nowMilli - files[j].lastModified() > 120000L) {
					try {
						String src_path = inDir + "/" + files[j].getName();
						BatchPreProcessor.baLog.info("Process file " + files[j].getName());
						String src_file = files[j].getName();
						boolean result = false;
						try {
							good = new StringBuilder();
							bad = new StringBuilder();
							result = process(src_path, now);
						} catch (Exception e) {
							BatchPreProcessor.log.error("process error store batch file to problem dir");
							if (probDir != null) {
								File newF = new File(probDir, src_file + "_" + timeStamp.format(now));
								boolean rv = copy(files[j], newF);
								BatchPreProcessor.baLog.info("copy file [" + src_path + "] to new path ["
										+ newF.getAbsolutePath() + "] outcome=" + rv);
								if (rv) {
									boolean deleteOutcome = files[j].delete();
									BatchPreProcessor.baLog
											.info("Delete file " + src_path + " outcome=" + deleteOutcome);
								}
							}
						}
						if (result) {
							File newF2 = new File(archive_dir, String.valueOf(src_file));
							boolean rv2 = copy(files[j], newF2);
							BatchPreProcessor.baLog.info("copy file [" + src_path + "] to new path ["
									+ newF2.getAbsolutePath() + "] outcome=" + rv2);
							if (rv2) {
								boolean deleteOutcome2 = files[j].delete();
								BatchPreProcessor.baLog.info("Delete file " + src_path + " outcome=" + deleteOutcome2);
							}
						} else if (probDir != null) {
							BufferedWriter writer = null;
							boolean rv1 = true;
							if (good.length() > 0) {
								File newF = new File(archive_dir, String.valueOf(src_file));
								try {
									writer = new BufferedWriter(new FileWriter(newF));
									writer.write(good.toString());
								} catch (IOException e) {
									rv1 = false;
								} finally {
									try {
										if (writer != null) {
											writer.close();
										}
									} catch (Exception ex2) {
									}
								}
								BatchPreProcessor.baLog.info("copy file [" + src_path + "] to new path ["
										+ newF.getAbsolutePath() + "] outcome=" + rv1);
							}
							File newF2 = new File(probDir, String.valueOf(src_file) + "_" + timeStamp.format(now));
							boolean rv2 = true;
							try {
								writer = new BufferedWriter(new FileWriter(newF2));
								writer.write(bad.toString());
							} catch (IOException e) {
								rv2 = false;
							} finally {
								try {
									if (writer != null) {
										writer.close();
									}
								} catch (Exception ex2) {
								}
							}
							BatchPreProcessor.baLog.info("copy file [" + src_path + "] to new path ["
									+ newF2.getAbsolutePath() + "] outcome=" + rv2);
							if (rv1 && rv2) {
								boolean deleteOutcome2 = files[j].delete();
								BatchPreProcessor.baLog.info("Delete file " + src_path + " outcome=" + deleteOutcome2);
							}
						}
					} catch (Exception e2) {
						BatchPreProcessor.baLog.error((Object) ("error process file " + files[j]));
					}
				}
			}
		}

	}

	protected boolean process(String fname, Date now) {
		boolean outcome = true;
		boolean outcome1 = true;
		int count = 0;
		String lname = String.valueOf(fname) + "_" + timeStamp.format(now);
		Logger llog = Logger.getLogger(lname);
		llog.setAdditivity(false);
		Layout layout = (Layout) new PatternLayout("%d [%p] - %m%n");
		File f = new File(fname);
		FileAppender fa = null;
		FileInputStream in = null;
		BufferedInputStream bin = null;
		try {
			fa = new FileAppender(layout, logDir + "/" + f.getName() + "_" + timeStamp.format(now) + ".log");
			llog.addAppender((Appender) fa);
			llog.info((Object) ("Process file " + fname));
			in = new FileInputStream(f);
			bin = new BufferedInputStream(in);
			ByteArrayOutputStream bb = new ByteArrayOutputStream();
			StringBuilder record = new StringBuilder();
			int r = bin.read();
			int i = 0;
			while (r != -1) {
				bb.write(r);
				try {
					String s = "";
					ByteArrayOutputStream baos = new ByteArrayOutputStream();
					if (i == 11) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("ic: " + s);
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: ic, value: " + s);
							BatchPreProcessor.log.error("format error, space expected");
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file format error");
						}
					}
					if (i == 524) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("left minutiae length: " + s.length());
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: left minutiae length");
							BatchPreProcessor.log.error("format error, space expected");
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1037) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("right minutiae length: " + s.length());
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: right minutiae length");
							BatchPreProcessor.log.error("format error, space expected");
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1041) {
						s = new String(bb.toByteArray()).trim();
						record.append(s);
						BatchPreProcessor.log.debug("left indicator: " + s);
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: left indicator, value: " + s);
							BatchPreProcessor.log.error("format error, space expected");
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1045) {
						s = new String(bb.toByteArray()).trim();
						record.append(s);
						BatchPreProcessor.log.debug("right indicator: " + s);
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: right indicator, value: " + s);
							BatchPreProcessor.log.error("format error, space expected");
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1056) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("member number: " + s);
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: member number, value: " + s);
							BatchPreProcessor.log.error("format error, space expected , " + r);
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1076) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("cif number: " + removeLeadingZeros(s));
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: cif number, value: " + s);
							BatchPreProcessor.log.error("format error, space expected , " + r);
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1087) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("download date: " + s);
						BatchPreProcessor.log.debug("download date: " + sdf.format(parseDate(s)));
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: download date, value: " + s);
							BatchPreProcessor.log.error("format error, space expected , " + r);
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1089) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("store: " + s);
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: store, value: " + s);
							BatchPreProcessor.log.error("format error, space expected , " + r);
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1091) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("channel: " + s);
						bb = new ByteArrayOutputStream();
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						++i;
						if (r != 32) {
							BatchPreProcessor.log.error("Validation failed for field: channel, value: " + s);
							BatchPreProcessor.log.error("format error, space expected , " + r);
							llog.error((Object) "format error, space expected");
							throw new Exception("Batch file  format error");
						}
					}
					if (i == 1093) {
						s = new String(bb.toByteArray());
						record.append(s);
						BatchPreProcessor.log.debug("verified: " + s);
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						if (r != 13) {
							BatchPreProcessor.log.error("Validation failed for field: verified, value: " + s);
							BatchPreProcessor.log.error("format error , expect [13] , get " + r);
							llog.error((Object) ("format error, expect [13] , get " + r));
							outcome = false;
							outcome1 = false;
						}
						r = bin.read();
						baos = new ByteArrayOutputStream();
						baos.write(r);
						record.append(new String(baos.toByteArray()));
						if (r != 10) {
							BatchPreProcessor.log.error("Validation failed for field: verified, value: " + s);
							llog.error((Object) ("format error, expect [10] , get " + r));
							outcome = false;
							outcome1 = false;
						}
						if (outcome) {
							good.append(record);
						} else {
							bad.append(record);
						}
						outcome = true;
						record = new StringBuilder();
						i = -1;
						++count;
						bb = new ByteArrayOutputStream();
					}
				} catch (Exception e2) {
					BatchPreProcessor.baLog.error((Object) ("Error processing batch file " + fname), (Throwable) e2);
					outcome = false;
					outcome1 = false;
				}
				r = bin.read();
				++i;
			}
			String a = new String(bb.toByteArray());
			if (a.length() > 0) {
				bad.append(record).append(a);
			}
			BatchPreProcessor.baLog
					.info((Object) ("Filename:" + fname + " number of entries batch processed [" + count + "]"));
			llog.info((Object) ("Filename:" + fname + " number of entries batch processed [" + count + "]"));
			bin.close();
			in.close();
		} catch (Exception e3) {
			BatchPreProcessor.baLog.error((Object) ("process file " + fname + " problem "), (Throwable) e3);
			llog.error((Object) ("process file " + fname + " problem "), (Throwable) e3);
			outcome1 = false;
		}
		try {
			if (in != null) {
				in.close();
			}
			if (bin != null) {
				bin.close();
			}
		} catch (Exception ex2) {
		}
		if (fa != null) {
			fa.close();
		}
		return outcome1;
	}

	protected Date parseDate(String v) throws Exception {
		Calendar c = Calendar.getInstance();
		StringTokenizer t = new StringTokenizer(v, "-");
		String yr = t.nextToken();
		String m = t.nextToken();
		String d = t.nextToken();
		c.set(1, Integer.parseInt(yr));
		c.set(2, Integer.parseInt(m) - 1);
		c.set(5, Integer.parseInt(d));
		c.set(10, 0);
		c.set(12, 0);
		c.set(13, 0);
		c.set(14, 0);
		return c.getTime();
	}

	protected boolean copy(File src, File dst) throws IOException {
		boolean rv = false;
		try {
			InputStream in = new FileInputStream(src);
			OutputStream out = new FileOutputStream(dst);
			byte[] buf = new byte[1024];
			int len;
			while ((len = in.read(buf)) > 0) {
				out.write(buf, 0, len);
			}
			in.close();
			out.close();
			rv = true;
		} catch (IOException e) {
			rv = false;
		}
		return rv;
	}

	public String removeLeadingZeros(String text) {
		int i;
		for (i = 0; i < text.length() && text.charAt(i) == '0'; ++i)
			;
		BatchPreProcessor.log.info("CIF = " + text.substring(i, text.length()));
		return text.substring(i, text.length());
	}

	public void stop() {
		stop = true;
		thread.interrupt();
	}

	public static void main(String[] argv) {
		BatchPreProcessor bp = new BatchPreProcessor();
		bp.init(argv[0], argv[1], argv[2], argv[3], argv[4]);
	}
}
