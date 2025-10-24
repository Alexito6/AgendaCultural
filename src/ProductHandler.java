import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class ProductHandler extends DefaultHandler {
    private String elementoActual;
    private StringBuilder valores;
    @Override
    public void startDocument(){
        System.out.println("Empezamos el análisis...");
    }
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes){
        elementoActual=localName;
        valores=new StringBuilder();
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        if (valores!=null){
            valores.append(ch,start,length);
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {

    }

    @Override
    public void endDocument() throws SAXException {

    }
}
