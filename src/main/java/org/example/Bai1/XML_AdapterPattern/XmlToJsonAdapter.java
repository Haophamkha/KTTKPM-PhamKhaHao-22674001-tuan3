package org.example.Bai1.XML_AdapterPattern;

public class XmlToJsonAdapter implements JsonService {
    private XmlService xmlService;

    public XmlToJsonAdapter(XmlService xmlService) {
        this.xmlService = xmlService;
    }

    @Override
    public String getJsonData() {
        String xml = xmlService.getXmlData();
        // Convert XML → JSON (giả lập)
        return "{ \"data\": \"Hello XML\" }";
    }
}