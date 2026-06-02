package com.demo;

public class Appointment {
	//dependent object
	private Doctor doctor;
	private Patient patient;
	private Payment payment;
	private OrderPage orderpage;
	private Notification notification;
	
	
	
	public Doctor getDoctor() {
		return doctor;
	}



	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}



	public Patient getPatient() {
		return patient;
	}



	public void setPatient(Patient patient) {
		this.patient = patient;
	}



	public Payment getPayment() {
		return payment;
	}



	public void setPayment(Payment payment) {
		this.payment = payment;
	}



	public OrderPage getOrderpage() {
		return orderpage;
	}



	public void setOrderpage(OrderPage orderpage) {
		this.orderpage = orderpage;
	}



	public Notification getNotification() {
		return notification;
	}



	public void setNotification(Notification notification) {
		this.notification = notification;
	}



	public void appointmentDetails()
	{
		doctor.doctorAvailability();
		patient.validPatient();
		payment.processPayment();
		orderpage.generatedOrderPage();
		notification.sendNotification();
		System.out.println("appointment is successfully completed...");
	}
	 
	
}
