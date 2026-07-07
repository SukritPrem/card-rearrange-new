import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import com.fasterxml.jackson.core.type.TypeReference;
import data.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import service.ReArrangeCard;
import service.Utilhelp;

import java.io.File;
import java.io.IOException;
import java.io.File;
import java.io.IOException;

import static java.lang.IO.print;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws ParserConfigurationException, IOException, SAXException {


    while (true) {
        File xmlFile = new File("Input/Configuration.xml");

        if (xmlFile.exists() && xmlFile.isFile()) {
            System.out.println("File found: " + xmlFile.getAbsolutePath());
            ReadFileXML f = new ReadFileXML();
            XMLvalue v = f.read(xmlFile);


            File folder = new File("./Input/");
            File[] listOfFiles = folder.listFiles();
            ObjectMapper mapper = new ObjectMapper();

            assert listOfFiles != null;
            ExecutorService executor = Executors.newFixedThreadPool(v.getThead());

            for (File file : listOfFiles) {
                if (file.isFile()) {
//                    System.out.println(v.getmode());
                    executor.submit(()->{
                        System.out.println("[" + Thread.currentThread().getName() + "]");
                        if (file.getName().endsWith(".json") && v.getmode() == 1) {
                            List<Account> accounts = null;
                            try {
                                accounts = ReArrangeCard.covert(file);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                            Output output = new Output(String.valueOf(accounts.size()),accounts);
                            File folderOutput = new File("./Output/");
                            try {
                                mapper.writeValue(new File(folderOutput, file.getName()), output);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                            file.delete();
                            xmlFile.delete();
                        }
                    });

                }
            }
            executor.shutdown();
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
                XMLvalue v = new XMLvalue();

                Document document = builder.parse(file);
                NodeList nodeList = document.getElementsByTagName("Thread");
                Node node = nodeList.item(0);
                String value = node.getTextContent();
                v.setThread((Integer.parseInt(value)));
                nodeList = document.getElementsByTagName("Mode");
                node = nodeList.item(0);
                value = node.getTextContent();
                v.setMode((Integer.parseInt(value)));
                return v;
            }
        }

        class XMLvalue{
            int thread;
            int mode;

            public void setThread(int x){
                this.thread = x;
            }

            public void setMode(int x){
                this.mode = x;
            }

            public int getThead(){
                return thread;
            }

            public int getmode(){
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

        class Calculate implements Runnable {
            @Override
            public void run() {
                System.out.println("Thread is running via Runnable interface.");
            }
        }



