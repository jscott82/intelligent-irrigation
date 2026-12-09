import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;


public class Weather {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			
		DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
		DocumentBuilder docBuilder;
		docBuilder = docFactory.newDocumentBuilder();
 
		// root elements
		Document doc = docBuilder.newDocument();
		Element rootElement = doc.createElement("NDFDgenByDay");
		doc.appendChild(rootElement);
		
		/*
			<SOAP-ENV:Envelope SOAP-ENV:encodingStyle="http://schemas.xmlsoap.org/soap/encoding/">
				<SOAP-ENV:Body>
					<ns6244:NDFDgenByDay>
						<latitude xsi:type="xsd:string">38.99</latitude>
						<longitude xsi:type="xsd:string">-77.01</longitude>
						<startDate xsi:type="xsd:string">2008-02-12</startDate>
						<numDays xsi:type="xsd:string">7</numDays>
						<Unit xsi:type="xsd:string">e</Unit>
						<format xsi:type="xsd:string">24 hourly</format>
					</ns6244:NDFDgenByDay>
				</SOAP-ENV:Body>
			</SOAP-ENV:Envelope>
		 */
		
		Element latElement = doc.createElement("latitude");
		latElement.appendChild(doc.createTextNode("38.99"));
		rootElement.appendChild(latElement);
		
		Element longElement = doc.createElement("longitude");
		longElement.appendChild(doc.createTextNode("-77.01"));
		rootElement.appendChild(longElement);
		
		Element dateElement = doc.createElement("startDate");
		dateElement.appendChild(doc.createTextNode("2014-02-10"));
		rootElement.appendChild(dateElement);

		Element numDaysElement = doc.createElement("numDays");
		numDaysElement.appendChild(doc.createTextNode("7"));
		rootElement.appendChild(numDaysElement);
		
		Element unitElement = doc.createElement("Unit");
		unitElement.appendChild(doc.createTextNode("e"));
		rootElement.appendChild(unitElement);

		Element formatElement = doc.createElement("format");
		formatElement.appendChild(doc.createTextNode("24 hourly"));
		rootElement.appendChild(formatElement);

		// write the content into xml file
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer = transformerFactory.newTransformer();
		DOMSource source = new DOMSource(doc);
		//StreamResult result = new StreamResult(new File("C:\\file.xml"));
		StreamResult result = new StreamResult(System.out);
		 
		transformer.transform(source, result);
		
		} catch (ParserConfigurationException | TransformerException e) {
			e.printStackTrace();
		}
		
	}

}
