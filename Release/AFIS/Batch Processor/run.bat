
set AFIS_HOME=.

set LIB=%AFIS_HOME%/jars

set CP=./;./conf/;%LIB%/log4j-core-2.24.3.jar;%LIB%/log4j-api-2.24.3.jar;%LIB%/log4j-1.2-api-2.24.3.jar;%LIB%/jsp-api.jar;%LIB%/jasper-compiler.jar;%LIB%/jasper-runtime.jar;%LIB%/tomcat-coyote.jar;%LIB%/tomcat-http.jar;%LIB%/naming-factory.jar;%LIB%/naming-resources.jar;%LIB%/servlet-api.jar;%LIN%/servlets-default.jar;%LIB%/commons-modeler.jar;%LIB%/tomcat-util.jar;%LIB%/commons-logging.jar;%LIB%/catalina-optional.jar;%LIB%/commons-el.jar;%LIB%/catalina.jar;%LIB%/afis.jar
set SP=%LIB%/spring.jar
set HB=%LIB%/hibernate3.jar;%LIB%/jta.jar;%LIB%/dom4j-1.6.jar;%LIB%/commons-collections-2.1.1.jar;%LIB%/ehcache-1.1.jar;%LIB%/cglib-2.1.jar;%LIB%/asm.jar;%LIB%/asm-attrs/jar;%LIB%/antlr-2.7.5H3.jar
set WS=%LIB%/jaxb-api.jar;%LIB%/jaxb-libs.jar;%LIB%/jaxb-impl.jar;%LIB%/jax-qname.jar;%LIB%/relaxngDatatype.jar;%LIB%/xsdlib.jar
set CM=%LIB%/commons-codec-1.3.jar;%LIB%/commons-dbcp-1.2.1.jar;%LIB%/commons-pool-1.2.jar
set DB=%LIB%/db2jcc.jar;%LIB%/db2jcc_license_c.jar;%LIB%/db2jcc_license_cu.jar
set ENC=%LIB%/jasypt-1.9.3.jar
set CONF=%AFIS_HOME%/conf
echo Using JAVA_HOME:       %JAVA_HOME%

java -classpath %CP%;%SP%;%HB%;%WS%;%CM%;%DB%;%ENC%;%CONF% --add-opens java.base/java.lang=ALL-UNNAMED alltrix.afis.BatchProcessor ../../../StoreProcess2 ./archive ./errorArchive ./batchLog PALAU