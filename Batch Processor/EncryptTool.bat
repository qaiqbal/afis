set AFIS_HOME=.

set LIB=%AFIS_HOME%/jars

set CP=%LIB%/jasypt-1.9.3.jar;%LIB%/afis.jar

java -classpath %CP% -DAPP_ENCRYPTION_KEY="MySecretEncryptionKey" alltrix.afis.encrypttool.EncryptTool iqbal