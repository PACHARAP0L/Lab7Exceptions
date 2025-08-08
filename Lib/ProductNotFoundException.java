package Lib;
/*
     * check Exception ที่จะถูกโยนเมื่อไม่พบสินค้า
     */
public class ProductNotFoundException extends Exception{
    public ProductNotFoundException(String message){
        super(message);
    }

}
