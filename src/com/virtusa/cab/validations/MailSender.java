package com.virtusa.cab.validations;


import java.util.Properties;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;


public class MailSender
{

public static void main(String [] args) 
{ 
	// email ID of Recipient.
	String recipient = "natsu@gmail.com";

	// email ID of Sender.
	String sender = "blackcloverasta391@gmail.com";

	// using host as localhost
	String host = "127.0.0.1";

	// Getting system properties
	Properties properties = System.getProperties();

	// Setting up mail server
	properties.setProperty("mail.smtp.host", host);

	// creating session object to get properties
	Session session = Session.getDefaultInstance(properties);

	try
	{
		// MimeMessage object.
		MimeMessage message = new MimeMessage(session);

		// Set From Field: adding senders email to from field.
		message.setFrom(new InternetAddress(sender));

		// Set To Field: adding recipient's email to from field.
		message.addRecipient(Message.RecipientType.TO, new InternetAddress(recipient));

		// Set Subject: subject of the email
		message.setSubject("This is Subject");

		// set body of the email.
		message.setContent("<h1>This is a HTML text</h1>","text/html");

		// Send email.
		Transport.send(message);
		System.out.println("Mail successfully sent");
	}
	catch (MessagingException mex) 
	{
		mex.printStackTrace();
	}
}
}
