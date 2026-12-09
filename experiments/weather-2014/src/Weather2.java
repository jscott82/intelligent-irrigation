import javax.xml.soap.*;

//import org.w3c.dom.Document;

public class Weather2 {

	public static void main(String args[]) throws Exception {
		// Create SOAP Connection
		SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
		SOAPConnection soapConnection = soapConnectionFactory.createConnection();

		// Send SOAP Message to SOAP Server
		String url = "http://graphical.weather.gov/xml/SOAP_server/ndfdXMLserver.php";
		SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(), url);
				
		// print SOAP Response
		System.out.print("Response SOAP Message:");
		soapResponse.writeTo(System.out);

		//Document responseDoc = (Document) soapResponse.getSOAPBody();
		
		soapConnection.close();
	}

	private static SOAPMessage createSOAPRequest() throws Exception {
		MessageFactory messageFactory = MessageFactory.newInstance();
		SOAPMessage soapMessage = messageFactory.createMessage();
		SOAPPart soapPart = soapMessage.getSOAPPart();

		// SOAP Envelope
		SOAPEnvelope envelope = soapPart.getEnvelope();

		// SOAP Body
		SOAPBody soapBody = envelope.getBody();
		SOAPElement rootElem = soapBody.addChildElement("NDFDgen");

		SOAPElement latitudeElem = rootElem.addChildElement("latitude");
		latitudeElem.addTextNode("38.99");
		
		SOAPElement longitudeElem = rootElem.addChildElement("longitude");
		longitudeElem.addTextNode("-77.01");
		
		SOAPElement productElem = rootElem.addChildElement("product");
		productElem.addTextNode("time-series");
	
		SOAPElement startTimeElem = rootElem.addChildElement("startTime");
		startTimeElem.addTextNode("2014-02-09T00:00:00");
		
		SOAPElement endTimeElem = rootElem.addChildElement("endTime");
		endTimeElem.addTextNode("2014-02-11T23:59:00");
		
		SOAPElement unitElem = rootElem.addChildElement("Unit");
		unitElem.addTextNode("e");

		SOAPElement parmsElem = rootElem.addChildElement("weatherParameters");
		SOAPElement maxtElem = parmsElem.addChildElement("maxt");
		maxtElem.addTextNode("1");
		
		SOAPElement mintElem = parmsElem.addChildElement("mint");
		mintElem.addTextNode("1");

		SOAPElement pop12Elem = parmsElem.addChildElement("pop12");
		pop12Elem.addTextNode("1");

		soapMessage.saveChanges();

		/* Print the request message */
		System.out.print("Request SOAP Message:");
		soapMessage.writeTo(System.out);
		System.out.println();
		return soapMessage;
	}
}
