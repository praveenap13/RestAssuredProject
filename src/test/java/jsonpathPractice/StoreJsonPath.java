package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;
import java.util.Map;

public class StoreJsonPath {

    public static void main(String[] args) {

        File storefile =new File(System.getProperty("user.dir")+"/src/test/resource/store.json");
        JsonPath storejsonPath=new JsonPath(storefile);

//         String store1 = storejsonPath.getString("store");
//        System.out.println(store1);

//        Map<String,Object> store = storejsonPath.getMap("store");
//        System.out.println(store);
//
//        List<String> titles = storejsonPath.getList("store.book.title");
//        System.out.println(titles);

//        List<String> author= storejsonPath.getList("store.book.author");
//        System.out.println(author);
//        String book1= storejsonPath.getString("store.book[1].author");
//        System.out.println(book1);
//        String lastbook= storejsonPath.getString("store.book[-1].author");//last one
//        System.out.println(lastbook);
       String lastbook= storejsonPath.getString("store.book[-2].author");//last two
       System.out.println(lastbook);
//
//        Object bookprice= storejsonPath.get("store.book[0].price");
//        System.out.println(bookprice);
//
//        double bookprice2= storejsonPath.getDouble("store.book[0].price");
//        System.out.println(bookprice2);
//        String bookprice3= storejsonPath.getString("store.book[0].price");
//        System.out.println(bookprice3);
//
//        String title=    storejsonPath.getString("store.book.find { it.category == 'fiction' }.title");
//        System.out.println(title);
        List<Map<String,Object>> fictions=  storejsonPath.getList("store.book.findAll{it.category == 'fiction'}");
        System.out.println(fictions);
//
//        String category=    storejsonPath.getString("store.book.find { it.price > 11 }.category");
//        System.out.println(category);
//
//        // Extracting the title of books that have a price greater than 9 and belong to the 'fiction' category
//        List<String> booktitle2=    storejsonPath.getList("store.book.findAll{ it.price > 9 & it.category == 'fiction' }.title");
//        System.out.println(booktitle2);
        System.out.println(storejsonPath.getInt("store.book.size()"));//3
        System.out.println(storejsonPath.getInt("store.size()"));//2  //2 object :book bicycle
    }
}
