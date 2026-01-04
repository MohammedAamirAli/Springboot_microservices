package com.microservice.OrderManagementService.Model;

import lombok.*;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table
public class ItemQuantity {
    @Id
    private int itemid;
    private int itemprice;
    private String itemname;
    private int itemQuantity;
    
    
	public ItemQuantity(int itemid, int itemprice, String itemname, int itemQuantity) {
		super();
		this.itemid = itemid;
		this.itemprice = itemprice;
		this.itemname = itemname;
		this.itemQuantity = itemQuantity;
	}
	public int getItemid() {
		return itemid;
	}
	public void setItemid(int itemid) {
		this.itemid = itemid;
	}
	public int getItemprice() {
		return itemprice;
	}
	public void setItemprice(int itemprice) {
		this.itemprice = itemprice;
	}
	public String getItemname() {
		return itemname;
	}
	public void setItemname(String itemname) {
		this.itemname = itemname;
	}
	public int getItemQuantity() {
		return itemQuantity;
	}
	public void setItemQuantity(int itemQuantity) {
		this.itemQuantity = itemQuantity;
	}
    
    

}
