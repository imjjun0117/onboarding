package dc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import net.sf.log4jdbc.Log4jdbcProxyDataSource;
import net.sf.log4jdbc.tools.Log4JdbcCustomFormatter;
import net.sf.log4jdbc.tools.LoggingType;

public class DcDatabase {

    private static DataSource dataSource;

    /** 
     * DataSource 초기화
     */
    private static DataSource getDataSource() throws Exception {

        if (dataSource == null) {

        	//tomcat context.xml 설정
            Context ctx = new InitialContext();
            DataSource originalDs = (DataSource) ctx.lookup("java:comp/env/jdbc/tibero");

            // 쿼리 로그 생성
            Log4jdbcProxyDataSource proxy = new Log4jdbcProxyDataSource(originalDs);

            Log4JdbcCustomFormatter fmt = new Log4JdbcCustomFormatter();
            fmt.setSqlPrefix("\n\nSQL => ==============================\n");
            fmt.setLoggingType(LoggingType.MULTI_LINE);

            proxy.setLogFormatter(fmt);

            dataSource = proxy;
        }

        return dataSource;
    }

    /**
     * 커넥션 생성
     * @return
     * @throws Exception
     */
    public static Connection getConnection() throws Exception {
        return getDataSource().getConnection();
    }

    /**
     * 버퍼 close
     * @param rs
     * @param ps
     * @param conn
     */
    public static void close(ResultSet rs, PreparedStatement ps, Connection conn) {

        try { if (rs != null) rs.close(); } catch (Exception ignored) {}
        try { if (ps != null) ps.close(); } catch (Exception ignored) {}
        try { if (conn != null) conn.close(); } catch (Exception ignored) {}
    }
}
