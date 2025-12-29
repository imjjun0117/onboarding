# onboarding

## Runtime Environment
- Apache Tomcat v8.5

---

## Database Configuration

Tomcat JNDI를 이용하여 Tibero DB를 연동한다.

### 1. Tomcat context.xml 설정

Tomcat `context.xml` 파일에 아래 JNDI Resource를 추가한다.

**파일 위치**

### 2. JNDI Resource 설정

```xml
<Resource
    name="jdbc/tibero"
    auth="Container"
    type="javax.sql.DataSource"
    factory="org.apache.tomcat.jdbc.pool.DataSourceFactory"
    driverClassName="com.tmax.tibero.jdbc.TbDriver"
    url="jdbc:tibero:thin:@52.79.189.228:8629:tibero"
    username="onboarding"
    password="dcircus0314"
    initialSize="0"
    minIdle="0"
    maxIdle="3"
    maxActive="5"
    maxWait="5000"
    validationQuery="SELECT 1 FROM dual"
    validationInterval="30000"
    testWhileIdle="true"
/>
