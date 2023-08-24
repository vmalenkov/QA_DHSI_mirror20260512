//package utility;
//
//import java.sql.Connection;
//import java.sql.DatabaseMetaData;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.text.SimpleDateFormat;
//
//public class SqLiteUtil {
//
//	public static void main(String[] args) {
//		// TODO: SQLite integration
//		String url = "jdbc:sqlite:C:/01.MOH/02.Func/02.Automation/PHIX/framework/TAF/common/testdata/taf.db";
//		try {
//			int runid = openRun(url,"started");
//
//			closeRun(url, runid,"completed", 1);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		// String sql = null;
//		// try (Connection conn = DriverManager.getConnection(url)) {
//		// if (conn != null) {
//		// DatabaseMetaData meta = conn.getMetaData();
//		// System.out.println("The driver name is " + meta.getDriverName());
//		// //System.out.println("A new database has been created.");
//		//
//		// Statement stmt = conn.createStatement();
//		//
//		// for(int i = 2; i <1000; i++){
//		// sql = "insert into users (name) values ('Test Test_" +
//		// Integer.valueOf(i) + "');";
//		// // stmt.execute(sql);
//		// }
//		//
//		// sql = "select * from users;";
//		// ResultSet rs = stmt.executeQuery(sql);
//		//
//		// while (rs.next()) {
//		// System.out.println(rs.getInt("id") + "\t" +
//		// rs.getString("name"));
//		// }
//		// }
//		//
//		// } catch (SQLException e) {
//		// System.out.println(e.getMessage());
//		// }
//		//
//		// System.exit(1);
//		// //TODO: END SQLite integration
//
//	}
//
//	public static int openRun(String url, String comments) throws Exception {
//		PreparedStatement  stmt = null;
//		Connection conn = openConnection(url);
//		if (conn == null) {
//			throw new SQLException("Cannot open connection [" + url + "]");
//		}
//		int run_id = 0;
//		try {
//			String sql = "insert into run (created_by,sart_dtt,comments,status) values (?,?,?,?)";
//			stmt = conn.prepareStatement(sql);
//			stmt.setString(1, System.getProperty("user.name"));
//			stmt.setString(2, getCurrentTimeStamp());
//			stmt.setString(3, comments);
//			stmt.setInt(4, 0);
//			
//			stmt.executeUpdate();
//			//conn.commit();
//			
//			sql = "select max(id) as 'id' from run;";
//			stmt = conn.prepareStatement(sql);
//			ResultSet rs = stmt.executeQuery();
//			run_id = rs.getInt("id");
//			
//		} catch (Exception e) {
//			//conn.rollback();
//			throw e;
//		} finally {
//			if(stmt != null) stmt.close();
//			conn.close();
//		}
//
//		return run_id;
//	}
//
//	public static boolean closeRun(String url, int runid, String comments, int status) throws Exception {
//		Connection conn = openConnection(url);
//		PreparedStatement  stmt = null;
//		if (conn == null) {
//
//			throw new SQLException("Cannot open connection [" + url + "]");
//		}
//		try {
//
//			String sql = "update run set " 
//					+ "comments=?"
//					+ ",status=?" 
//					+ ",end_dtt=?" 
//					+ " where id=?;";
//			
//			stmt = conn.prepareStatement(sql);
//			stmt.setString(1, comments);
//			stmt.setInt(2, status);
//			stmt.setString(3, getCurrentTimeStamp());
//			stmt.setInt(4, runid);
//			int rownum = stmt.executeUpdate();
//			//conn.commit();
//			return (rownum > 0);
//		} catch (Exception e) {
//			//conn.rollback();
//			throw e;
//		} finally {
//			if(stmt != null) stmt.close();
//			conn.close();
//		}
//
//	}
//	
//	public static int insertRunLog(String url, int runid, String details, int log_type_id) throws Exception {
//		PreparedStatement  stmt = null;
//		Connection conn = openConnection(url);
//		if (conn == null) {
//			throw new SQLException("Cannot open connection [" + url + "]");
//		}
//		int rowsupdated = 0;
//		try {
//			String sql = "insert into run_log (runid,ctreated_dtt,created_by,details,log_type) values (?,?,?,?,?)";
//			stmt = conn.prepareStatement(sql);
//			stmt.setInt(1, runid);
//			stmt.setString(2, getCurrentTimeStamp());
//			stmt.setString(3, System.getProperty("user.name"));
//			stmt.setString(4, details);
//			stmt.setInt(5, log_type_id);
//			
//			rowsupdated = stmt.executeUpdate();
//			//conn.commit();
//		} catch (Exception e) {
//			//conn.rollback();
//			throw e;
//		} finally {
//			if(stmt != null) stmt.close();
//			conn.close();
//		}
//
//		return rowsupdated;
//	}
//	
//	public static int deleteRunLog(String url, Integer runid) throws Exception {
//		PreparedStatement  stmt = null;
//		Connection conn = openConnection(url);
//		
//		if (conn == null) {
//			throw new SQLException("Cannot open connection [" + url + "]");
//		}
//		int rowsupdated = 0;
//		try {
//			
//			String sql = "delete from run_log";
//			if(runid!= null){
//				sql += " where runid=?;";
//				stmt = conn.prepareStatement(sql);
//				stmt.setInt(1, runid);
//			}else{
//				sql += " ;";
//				stmt = conn.prepareStatement(sql);
//			}
//			
//			
//			rowsupdated = stmt.executeUpdate();
//			
//			sql = "delete from run";
//			if(runid!= null){
//				sql += " where id=?;";
//				stmt = conn.prepareStatement(sql);
//				stmt.setInt(1, runid);
//			}else{
//				sql += " ;";
//				stmt = conn.prepareStatement(sql);
//			}			
//			
//			rowsupdated = stmt.executeUpdate();
//			//conn.commit();
//		} catch (Exception e) {
//			//conn.rollback();
//			throw e;
//		} finally {
//			if(stmt != null) stmt.close();			
//			conn.close();
//		}
//
//		return rowsupdated;
//	}
//
//	private static Connection openConnection(String dbURL) throws SQLException {
//		return DriverManager.getConnection(dbURL);
//	}
//	
//	private static String getCurrentTimeStamp() {
//
//		java.util.Date today = new java.util.Date();
//		return new SimpleDateFormat("MM/dd/yyyy HH:mm:ss.SSS").format(today.getTime());
//		//return new java.sql.Timestamp(today.getTime());
//
//	}
//
//}
