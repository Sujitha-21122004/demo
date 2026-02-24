package com.gst.gstEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table
public class Gst {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private int id;
 private int percentage;
 private int hsncode;
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public int getPercentage() {
	return percentage;
 }
 public void setPercentage(int percentage) {
	this.percentage = percentage;
 }
 public int getHsncode() {
	return hsncode;
 }
 public void setHsncode(int hsncode) {
	this.hsncode = hsncode;
 }
 @Override
 public String toString() {
	return "Gst [id=" + id + ", percentage=" + percentage + ", hsncode=" + hsncode + "]";
 }
 
}
