interface Document {
    void open();
}

class PdfDocument implements Document {
    public void open() {
        System.out.println("PDF Opened");
    }
}

class WordDocument implements Document {
    public void open() {
        System.out.println("Word Opened");
    }
}

class DocumentFactory {
    static Document createDocument(String type) {
        if (type.equalsIgnoreCase("pdf"))
            return new PdfDocument();
        else
            return new WordDocument();
    }
}

class Exercise2_FactoryMethodPattern {
    public static void main(String[] args) {
        String type = "pdf";
        Document doc = DocumentFactory.createDocument(type);
        doc.open();
    }
}