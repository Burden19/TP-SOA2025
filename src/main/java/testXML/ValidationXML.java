package testXML;

import java.io.File;
import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

public class ValidationXML {
    public static void main(String[] args) {
        File xmlFile = new File("src/main/resources/tourisme.xml");
        File xsdFile = new File("src/main/resources/tourisme.xsd");

        boolean isValid = validateXMLSchema(xsdFile, xmlFile);

        if (isValid) {
            System.out.println("Le fichier XML est valide par rapport au schéma XSD !");
        } else {
            System.out.println(" Le fichier XML n'est PAS valide !");
        }
    }


    public static boolean validateXMLSchema(File xsdFile, File xmlFile) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

            Schema schema = factory.newSchema(xsdFile);

            Validator validator = schema.newValidator();

            validator.validate(new StreamSource(xmlFile));

            return true;
        } catch (Exception e) {
            System.out.println("Erreur de validation : " + e.getMessage());
            return false;
        }
    }
}
