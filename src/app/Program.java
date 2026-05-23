package app;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import Entities.Order;
import Entities.OrderStatus;
import Entities.Product;
import db.DB;
import db.DbException;

public class Program {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		Connection conn = DB.getConnection();
		
		Statement st = conn.createStatement();
		
		//consultarProduto(st);
		
		//consultarPedido(st);
		
		vincularOrderProduct(st);
	
	}
	
	private static void consultarProduto(Statement st) throws SQLException {
		
		ResultSet rs = st.executeQuery("select * from tb_product");
		
		while (rs.next()) {
			
			Product p = criarProduct(rs);
			
			System.out.println(p);
		
		}
		
		
	}
	
	private static Product criarProduct(ResultSet rs) throws SQLException {
	
		Product p = new Product();
		
		p.setId(rs.getLong("product_id")); 
		p.setDescription(rs.getString("description")); 
		p.setName(rs.getString("nome")); 
		p.setPrice(rs.getDouble("price")); 
	    p.setUrlImage(rs.getString("image_uri"));
		
		return p;
	}
	
	private static void consultarPedido(Statement st) throws SQLException {
		
		ResultSet rs = st.executeQuery("select * from tb_order");
		
		while(rs.next()) {
			
			Order od = criarOrder(rs);
			
			System.out.println(od);
			
		}	
		
	}
	
	private static Order criarOrder(ResultSet rs) throws SQLException {
		
		Order od = new Order();
		
		od.setId(rs.getLong("order_id"));
		od.setLatitude(rs.getDouble("latitude"));
		od.setLongitude(rs.getDouble("longitude"));
		od.setMoment(rs.getTimestamp("moment").toInstant());
		od.setStatus(OrderStatus.values()[rs.getInt("status")]);
		
		return od;
		
	}
	
	private static void vincularOrderProduct(Statement st) throws SQLException {
		
		Map<Long, Order> orders = new HashMap<Long, Order>();
		Map<Long, Product> products = new HashMap<Long, Product>();
		
		ResultSet rs = st.executeQuery("SELECT * FROM tb_order\r\n"
				+ "INNER JOIN tb_order_product ON tb_order.id = tb_order_product.order_id\r\n"
				+ "INNER JOIN tb_product ON tb_product.id = tb_order_product.product_id");
		
		while (rs.next()) {
			
			
			
			Long id_order = rs.getLong("order_id");
			
			if (orders.get(id_order) == null) {
				Order order = criarOrder(rs);
				orders.put(id_order, order);
			}
			
			
			
			Long id_product = rs.getLong("product_id");
			
			if (products.get(id_product) == null) {
				Product product = criarProduct(rs);
				products.put(id_product, product);
			}
			
			orders.get(id_order).getProducts().add(products.get(id_product));
			
		}
		
	    for (Long order: orders.keySet()) {
			
	    	System.out.println(orders.get(order));
			
			for (Product product : orders.get(order).getProducts()) {
				System.out.println(product);
			}
			
			System.out.println();
			
		}
		
	}

}
