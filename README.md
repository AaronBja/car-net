public class VehiculeDAO {
    private Connection conn;
    private Statement stmt;
    
    public VehiculeDAO() throws SQLException {
        
        conn = ConnectionDao.getConnection();
        stmt = conn.createStatement();
                
    }
    
    public ResultSet getAllVehicule(){
        try {
            return stmt.executeQuery("SELECT * FROM Vehicule");
        } catch (SQLException e) {
            return null;
        }
    }
}
