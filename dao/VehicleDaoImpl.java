package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.VehicleNotFoundException;
import com.codegnan.model.Vehicle;
import com.codegnan.util.DBConnectionUtil;

public class VehicleDaoImpl implements VehicleDao{

	@Override
	public void save(Vehicle vehicle) {
		String sql="insert into vehicle(id,name,type,color,price)values(?,?,?,?,?)";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement pst=con.prepareCall(sql)){
			pst.setInt(1, vehicle.getId());
			pst.setString(2, vehicle.getName());
			pst.setString(3,vehicle.getType());
			pst.setString(4, vehicle.getColor());
			pst.setDouble(5,vehicle.getPrice());
			pst.executeUpdate();
			System.out.println("Vehicle saved :" + vehicle);
			}catch(SQLException e) {
				System.out.println("Save failed :" + e.getMessage());
		}
	}

	@Override
	public List<Vehicle> findAll() {
		List<Vehicle> list=new ArrayList<>();
		String sql="select * from vehicles";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				list.add(new Vehicle(rs.getInt(1),
						rs.getString(2),
						rs.getString(3),
						rs.getString(4),
						rs.getDouble(5)));
			}
			
		}catch(SQLException e) {
			System.out.println("Fetch all records failed :" + e.getMessage());
		}
		return list;
	}

	@Override
	public Vehicle findById(int id) throws VehicleNotFoundException {
		String sql="select * from vehicles where eid=?";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement pst=con.prepareCall(sql)){
			pst.setInt(1, id);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				return new Vehicle(rs.getInt(1),
						rs.getString(2),
						rs.getString(3),
						rs.getString(4),
						rs.getDouble(5));
			}else {
				throw new VehicleNotFoundException("Id not found :" + id);
			}
		}catch(SQLException e) {
			throw new VehicleNotFoundException("Database error :" + e.getMessage());
		}
	}

	@Override
	public void update(Vehicle vehicle) throws VehicleNotFoundException {
		String sql="update vehicles set name=?,type=?,color=?,price=? where id=?";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement pst=con.prepareCall(sql)){
		 pst.setString(1, vehicle.getName());
		 pst.setString(2, vehicle.getType());
		 pst.setString(3, vehicle.getColor());
		 pst.setDouble(4, vehicle.getPrice());
		 pst.setInt(5, vehicle.getId());
		 int rowsAffected=pst.executeUpdate();
		 if(rowsAffected==0) {
		  throw new VehicleNotFoundException("Id not found for update :" +vehicle.getId()); 
		 }else {
			 System.out.println("Updated:" + vehicle);
		 }
	}catch(SQLException e) {
		System.out.println("Updation failed:" + e.getMessage());
	}
		
	}
	@Override
	public void deleteById(int id) throws VehicleNotFoundException {
		String sql="delete from vehicles where id=?";
		try(Connection con=DBConnectionUtil.getConnection();
				PreparedStatement pst=con.prepareCall(sql)){
			pst.setInt(1, id);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==0) {
				throw new VehicleNotFoundException("Id not found for deletion: " +id);
			}else {
				System.out.println("Deleted :" +id);
			}
		}catch(SQLException e) {
			System.out.println("Deletion failed:" + e.getMessage());
		}
	}

}
