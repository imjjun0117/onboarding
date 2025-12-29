# seoultech-hcms

톰켓 런타임 이름은 : Apache Tomcat v8.5


1. DB 설정
 - tomcat context.xml 파일에 JNDI 설정
 1) 
 	<Resource name="jdbc/tibero" auth="Container" type="javax.sql.DataSource" 
	factory="org.apache.tomcat.jdbc.pool.DataSourceFactory"
	driverClassName="com.tmax.tibero.jdbc.TbDriver"
	url="jdbc:tibero:thin:@52.79.189.228:8629:tibero" username="onboarding" password="dcircus0314" 
	initialSize="0" minIdle="0" maxIdle="3" maxActive="5" maxWait="5000" 
	validationQuery="SELECT 1 from dual" validationInterval="30000"
	testWhileIdle="true" />