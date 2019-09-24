package com.intelligentControlSystems.helperFunctions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import com.intelligentControlSystems.Controller;

public class SendMail{
	
	private static Properties systemProperties = Controller.systemProperties;
	
	public static void send(String _messageText){    
		Boolean enabled = Boolean.valueOf(systemProperties.getProperty("mail.enabled"));
		if (enabled){
			byte[] templateBytes = null;
			try {		
				// 	Read the properties file, loading default parameters as well as a few additional ones
				final String mailFrom = systemProperties.getProperty("mail.smtp.from");
				final String mailPassword = systemProperties.getProperty("mail.smtp.password");
				String mailMessageFrom = systemProperties.getProperty("II.messageFrom");
				String mailRecipient = systemProperties.getProperty("II.recipient");
				String mailSubject = systemProperties.getProperty("II.subject");
				String mailFormat = systemProperties.getProperty("II.messageFormat");
				String returnURL = systemProperties.getProperty("II.returnURL");
				String htmlTemplateFile = systemProperties.getProperty("II.HTML_Template");
			
				Session session = Session.getDefaultInstance(systemProperties, new javax.mail.Authenticator() {
					@Override
					protected PasswordAuthentication getPasswordAuthentication() {
						return new PasswordAuthentication (mailFrom, mailPassword);
					}
				});	

				// Compose the message envelope
				MimeMessage message = new MimeMessage(session);
				message.setFrom(new InternetAddress(mailFrom));
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(mailRecipient));
				message.setSubject(mailSubject);

				// Format the message text. If html, load the template, otherwise just stick the raw message in a text email.
				if (mailFormat.equalsIgnoreCase("text/html")){
					Path templateFile = Paths.get(htmlTemplateFile);
					templateBytes = Files.readAllBytes(templateFile);
					String messageHTML = new String(templateBytes);
		
					// 	Update the template with actual messages
					messageHTML = messageHTML.replace("%controllerURL%", returnURL);
					messageHTML = messageHTML.replace("%from%", mailMessageFrom);
					messageHTML = messageHTML.replace("%messageHead%", "!! Error !!");
					messageHTML = messageHTML.replace("%message%", _messageText);
					message.setContent(messageHTML, "text/html" );
				} else {
					message.setText(_messageText);
				}
				Transport.send(message);
				
			}catch (MessagingException | IOException mex) {
				mex.printStackTrace();
			}
		}
	}
}