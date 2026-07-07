import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import data.Product;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.io.File;
import java.io.IOException;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws ParserConfigurationException, IOException, SAXException {


    while (true) {
        File xmlFile = new File("Input/test.xml");

        if (xmlFile.exists() && xmlFile.isFile()) {
            System.out.println("File found: " + xmlFile.getAbsolutePath());
            ReadFileXML file = new ReadFileXML();
            XMLvalue v = file.read(xmlFile);
            v.show();

//            System.exit(0);
//            xmlFile.delete();
//            break; // exit loop once found
        } else {
            System.out.println("Waiting for file...");
            try {
                Thread.sleep(2000); // wait 2 seconds before checking again
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

}

        class ReadFileXML{

            private XMLvalue read(File file) throws ParserConfigurationException, IOException, SAXException {


                // Create a DocumentBuilder
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();

                // Parse the XML file
                Document document = builder.parse(file);
                NodeList nodeList = document.getElementsByTagName("Configuration");
                XMLvalue v = new XMLvalue();
                for (int i = 0; i < nodeList.getLength(); i++) {
                    Node node = nodeList.item(i);
                    if(i == 0){
                        v.setThread((int) node.getTextContent().charAt(i));
                    }
                    if(i == 1){
                        v.setMode((int) node.getTextContent().charAt(i) );
                    }
                }
                return v;
            }
        }

        class XMLvalue{
            int thread;
            int mode;

            public void setThread(int x){
                thread = x;
            }

            public void setMode(int x){
                mode = x;
            }

            public int getThead(int x){
                return thread;
            }

            public int getmode(int y){
                return mode;
            }

            public void show(){
                System.out.println(thread + "and"+ mode);
            }
        }

        class ReaderJson {
            ReaderJson(){

            }
        }
