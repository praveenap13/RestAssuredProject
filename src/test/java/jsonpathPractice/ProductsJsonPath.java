package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;
import java.util.Map;
public class ProductsJsonPath {

    public static void main(String[] args) {

        File file = new File("./src/test/resource/products.json");
        JsonPath productsJsonPath = new JsonPath(file);

        //List<String> names =  productsJsonPath.getList("products[*].name");//IllegalArgumentException: Invalid JSON expression:
        // System.out.println(names);
//        String name = productsJsonPath.getString("products[0].name");
//        System.out.println(name);

//        //Extract All Products Names
//        List<String> names2 = productsJsonPath.getList("products.collect{ it.name}");
//        System.out.println(names2);
//        // Filter Products by Year (e.g., 2019)
//        List<Map<String, Object>> productsFrom2019 = productsJsonPath.getList("products.findAll { it.data.year == 2019 }");
//        System.out.println(productsFrom2019);

//        // Extract Product Information by ID   To extract details of the product with a specific ID (e.g., ID = "7"):
//
//        Map<String, Object> product7 = productsJsonPath.getMap("products.find{it.id=='7'}");
//        System.out.println(product7);

//        // Extract Price of Products Over $1500
//        // To extract the price of products with a price greater than $1500:

//        List<Double> prices = productsJsonPath.getList("products.findAll{it.data.price > 1500}.data.price");
//        System.out.println(prices);

//        // 5. Check for Product Containing a Specific CPU Model
//        // To check if any product contains the CPU model Intel Core i9:
//        boolean hasIntelCoreI9 = productsJsonPath.getBoolean("products.any{it.data['CPU model'] == 'Intel Core i9'}");
//        System.out.println("Contains Intel Core i9 CPU: " + hasIntelCoreI9);

//        // 6. Extract All CPU Models
//        // To collect all CPU models from the products:

        List<String> productWithCPUAll = productsJsonPath.getList("products.collect{it.data['CPU model']}");
        //"products.findAll{it.data['CPU model']}.data['CPU model']

          //System.out.println(productWithCPUAll);

//        //7. Get Product with Specific Hard Disk Size
//        //To filter and get products with a hard disk size of 1 TB:

//        List<Map<String, Object>> harddisk1 = productsJsonPath.getList("products.findAll{it.data['Hard disk size']=='1 TB'}");
//        System.out.println(harddisk1);

//        List<String> nameOfProducts  =   productsJsonPath.getList("products*.name");
//        System.out.println(nameOfProducts);

//        boolean nameOfProducts2 =   productsJsonPath.getBoolean("products.every{it.data.price>1500}");
//        System.out.println(nameOfProducts2);
//        boolean nameOfProducts3 =   productsJsonPath.getBoolean("products.any{it.data.price>1500}");
//        System.out.println(nameOfProducts3);

   }
        /*
           Explanation of Test Steps:
         Extract All Product Names: Using .collect { it.name } to extract all product names.

          Filter Products by Year (2019): Using .findAll { it.data.year == 2019 } to filter products by the year.

         Extract Product Details by ID: Using .find { it.id == '7' } to find the product by ID.

          Extract Expensive Products: Using .findAll { it.data.price > 1500 } to filter products that cost more than $1500.

         Check for Specific CPU Model: Using .any { it.data['CPU model'] == 'Intel Core i9'} to check if any product contains a specific CPU model.

        Extract CPU Models: Using .collect { it.data['CPU model'] } to collect all CPU models.

       Filter Products by Hard Disk Size: Using .findAll { it.data['Hard disk size'] == '1 TB' } to filter products by hard disk size.


         */
}
