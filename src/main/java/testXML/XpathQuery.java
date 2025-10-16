package testXML;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.*;
import java.io.File;
import java.util.Scanner;

public class XpathQuery {

    public static void main(String[] args) {
        try {

            File xmlFile = new File("src/main/resources/tourisme.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            XPathFactory xpathFactory = XPathFactory.newInstance();
            XPath xpath = xpathFactory.newXPath();

            Scanner scanner = new Scanner(System.in);
            System.out.println("Console XPath - Tourisme");
            System.out.println("Tapez une requête XPath ou 'exit' pour quitter.\n");

            while (true) {
                System.out.print("XPath > ");
                String query = scanner.nextLine().trim();

                if (query.equalsIgnoreCase("exit")) {
                    System.out.println("👋 Fin du programme.");
                    break;
                }

                try {
                    XPathExpression expression = xpath.compile(query);
                    Object result = expression.evaluate(doc, XPathConstants.NODESET);
                    NodeList nodes = (NodeList) result;

                    if (nodes.getLength() == 0) {
                        System.out.println("(Aucun résultat trouvé)");
                    } else {
                        for (int i = 0; i < nodes.getLength(); i++) {
                            System.out.println("- " + nodes.item(i).getTextContent());
                        }
                    }
                } catch (XPathExpressionException e) {
                    System.out.println(" Erreur dans la requête XPath : " + e.getMessage());
                }

                System.out.println();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
