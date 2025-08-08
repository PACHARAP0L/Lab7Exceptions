package Lib;
/*
     * check Exception ที่จะถูกโยนเมื่อพบการดำเนินการที่ไม่ถูกต้อง เช่น ลบสินค้าที่ไม่มีอยู่ในตะกร้า
     */
public class InvalidOperationException extends Exception{
    public InvalidOperationException(String message){
        super(message);
    }
}
