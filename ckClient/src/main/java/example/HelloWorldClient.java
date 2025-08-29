package example;

import mypackage.ClickhouseServiceService;

public class HelloWorldClient {
  public static void main(String[] argv) {
      mypackage.ClickhouseService service = new ClickhouseServiceService().getClickhouseServicePort();
      for (String clickhouseDatum : service.getClickhouseData()){
          System.out.println(clickhouseDatum);
      }

  }
}
