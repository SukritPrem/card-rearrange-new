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
        File xmlFile = new File("Input/test.xml");

        if (xmlFile.exists() && xmlFile.isFile()) {
            System.out.println("File found: " + xmlFile.getAbsolutePath());
            ReadFileXML f = new ReadFileXML();
            XMLvalue v = f.read(xmlFile);


            File folder = new File("./Input/");
            File[] listOfFiles = folder.listFiles();
            ObjectMapper mapper = new ObjectMapper();

            assert listOfFiles != null;
            for (File file : listOfFiles) {
                if (file.isFile()) {
                    System.out.println(file.getName());
                    List<Account> accounts = new ArrayList<>();
                    if (file.getName().endsWith(".json")) {
                        Cards c = mapper.readValue(file,Cards.class);

                        Map<String, List<CardDetail>> cardsByAccount = c.getCards().stream()
                                .collect(Collectors.groupingBy(CardDetail::getAccountNumber));

                        for (Map.Entry<String, List<CardDetail>> entry : cardsByAccount.entrySet()) {
                            String accountNumber = entry.getKey();
                            List<CardDetail> cards = entry.getValue();

                            Map<String, List<CardDetail>> cardsByProduct = cards.stream()
                                    .collect(Collectors.groupingBy(CardDetail::getProductName));

//                            System.out.println(accountNumber);

                            List<Product> listNewProduct = new ArrayList<>();
                            for (Map.Entry<String, List<CardDetail>> e : cardsByProduct.entrySet()) {
                                String product = e.getKey();
                                List<CardDetail> cardsProduct = e.getValue();

//                                System.out.println(product);
                                double sum = 0;
                                for( int i=0; i< cardsProduct.size();i++){
                                    CardDetail card = cardsProduct.get(i);
                                    sum = sum + Double.parseDouble(card.getBalance());
                                }
                                double roundedBalance = new BigDecimal(sum)
                                        .setScale(2, RoundingMode.HALF_UP)
                                        .doubleValue();


                                List<Detail> details = new ArrayList<>();
                                for( int i=0; i< cardsProduct.size();i++){
                                    Detail d = new Detail(cardsProduct.get(i).getCardNumber(),cardsProduct.get(i).getBalance(),Utilhelp.convertExpireDate(cardsProduct.get(i).getExpireDate()));
                                    details.add(d);
                                }

                                Product n = new Product(product,String.valueOf(roundedBalance), details);
                                listNewProduct.add(n);
                            }

                            Account a = new Account(accountNumber,listNewProduct);
//
                            accounts.add(a);
                        }

                        List<Account> accountList = accounts.stream()
                                .sorted(Comparator.comparing(Account::getAccountNumber))
                                .toList();
                        accountList.forEach(k -> {
                            // 1. Print the header account number
                            System.out.println("Account: " + k.getAccountNumber());

                            // 2. Loop and print each detail item safely
                            k.getDetails().forEach(p -> {
                                System.out.println("  Detail: " + p.getName());

                                p.getDetails().forEach(d ->{
                                    System.out.println(d.getCardNumber());
                                });
                            });
                        });
                        Output output = new Output(String.valueOf(accountList.size()),accountList);

                        File folderOutput = new File("./Output/");
                        mapper.writeValue(new File(folderOutput, file.getName()), output);
                    }


//                    System.out.println(file.getName());
                }
            }



            System.exit(0);
            Thread[] threads = new Thread[v.getThead()];

            for (int i = 0; i < v.getThead(); i++) {
                final int threadId = i; // Needed for reference inside the lambda

                Calculate c = new Calculate();
                threads[i] = new Thread(c);

                // Start the thread execution
                threads[i].start();
            }


            // 3. Optional: Wait for all threads to finish (Join loop)
            for (int i = 0; i < v.getThead(); i++) {
                try {
                    threads[i].join();
                } catch (InterruptedException e) {
                    System.out.println("Thread initialization interrupted: " + e.getMessage());
                }
            }

            System.out.println("All threads have finished execution.");


//            v.show();
            ObjectMapper objectMapper = new ObjectMapper();

//            System.exit(0);
//            xmlFile.delete();
            break; // exit loop once found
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



