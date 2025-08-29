
package mypackage;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the mypackage package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _GetClickhouseDataResponse_QNAME = new QName("http://service.gpsPro.aikfk/", "getClickhouseDataResponse");
    private final static QName _GetClickhouseData_QNAME = new QName("http://service.gpsPro.aikfk/", "getClickhouseData");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: mypackage
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetClickhouseData }
     * 
     */
    public GetClickhouseData createGetClickhouseData() {
        return new GetClickhouseData();
    }

    /**
     * Create an instance of {@link GetClickhouseDataResponse }
     * 
     */
    public GetClickhouseDataResponse createGetClickhouseDataResponse() {
        return new GetClickhouseDataResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetClickhouseDataResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.gpsPro.aikfk/", name = "getClickhouseDataResponse")
    public JAXBElement<GetClickhouseDataResponse> createGetClickhouseDataResponse(GetClickhouseDataResponse value) {
        return new JAXBElement<GetClickhouseDataResponse>(_GetClickhouseDataResponse_QNAME, GetClickhouseDataResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetClickhouseData }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.gpsPro.aikfk/", name = "getClickhouseData")
    public JAXBElement<GetClickhouseData> createGetClickhouseData(GetClickhouseData value) {
        return new JAXBElement<GetClickhouseData>(_GetClickhouseData_QNAME, GetClickhouseData.class, null, value);
    }

}
