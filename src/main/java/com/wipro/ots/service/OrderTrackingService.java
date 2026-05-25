package com.wipro.ots.service;

import java.util.ArrayList;

import com.wipro.ots.entity.Order;
import com.wipro.ots.entity.TrackingUpdate;
import com.wipro.ots.util.OrderNotFoundException;
import com.wipro.ots.util.TrackingOperationException;

public class OrderTrackingService {
		private ArrayList<Order> orders;
		private ArrayList<TrackingUpdate>updates;
 public OrderTrackingService (ArrayList<Order>orders , ArrayList<TrackingUpdate>updates) {
	 this.orders = orders;
	 this.updates = updates;
 }
 public void placeOrder(Order order) {
	 orders.add(order);
	 System.out.println("Order Placed Successfully!");
	 
 }
 public Order findOrder(String orderId) throws OrderNotFoundException{
	 for( Order o : orders) {
		 if(o.getOrderId().equals(orderId)) {
			 return o;
		 }
		 
	 }
	 throw new OrderNotFoundException(orderId);
	 
 }
 
 public void updateOrderStatus(String orderId, String newStatus) throws OrderNotFoundException {
	 boolean found = false;
	 for( Order o : orders) {
		 if(o.getOrderId().equals(orderId)) {
			 o.setStatus(newStatus);
			 found = true;
			 System.out.println("Order Status Updated Successfully!");
			 break;
		 }
		 if(!found) throw new OrderNotFoundException(orderId);
	 } 
 }
 public void addTrackingUpdate(String orderId, String date, String notes) throws OrderNotFoundException, TrackingOperationException{
	 if(notes == null) throw new TrackingOperationException("Notes cannot be empty!");
	 boolean found = false;

	 for( Order o : orders) {
		 if(o.getOrderId().equals(orderId)) {
			 found = true;
			 break;
		 }
	 }
	 if(!found) 	 
		 throw new OrderNotFoundException(orderId);
	 String updateId = "T_"+ (updates.size()+1);
	 TrackingUpdate t = new TrackingUpdate(updateId,orderId,date,notes);
	 updates.add(t);

 }
 public ArrayList<TrackingUpdate> getTrackingHistory(String orderId) throws OrderNotFoundException{
	 ArrayList<TrackingUpdate> history = new ArrayList<>();
	 boolean found = false;
	 for(TrackingUpdate t : updates) {
		 if(t.getOrderId().equals(orderId))
			 found = true;
			 history.add(t);
		 
	 }
	 if(!found) throw new OrderNotFoundException(orderId);
	 return history;
 }
 public void cancelOrder(String orderId) throws OrderNotFoundException{
	 boolean found = false;
	 for(int i = 0 ; i< orders.size();i++) {
		 if(orders.get(i).getOrderId().equals(orderId))
			 found =true;
		 	orders.remove(i);
		 	System.out.println("Order cancelled Successfully!");
		 	break;
	 }
	 
	 if(!found) throw new OrderNotFoundException(orderId);
	 
	 for (int i = 0; i < updates.size(); i++) {
	        if (updates.get(i).getOrderId().equals(orderId)) {
	            updates.remove(i);
	            i--;
	        }
	 }
 }
 public void displayAllOrders() {
	 for( Order o : orders) {
		 System.out.println(o.toString());
	 }
 }
}
