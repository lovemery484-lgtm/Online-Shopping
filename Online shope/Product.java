

/**
 * @author AM
 * @version 1.0
 * @created 11-Nov-2025 10:19:52 AM
 */
public class Product {

	private int pro_Id;
	protected string pro_name;
	protected string pro_type;
	public Order m_Order;
	public Payment m_Payment;
	public ShopingCart m_ShopingCart;

	public Product(){

	}

	public void finalize() throws Throwable {

	}

	public int getProd_Id(){
		return 0;
	}

	public string getProd_Name(){
		return "";
	}

	public string getProd_Type(){
		return "";
	}

	/**
	 * 
	 * @param string
	 */
	public void setPro_Name(string string){

	}

	/**
	 * 
	 * @param int
	 */
	public void setProd_Id(int int){

	}

	/**
	 * 
	 * @param string
	 */
	public void setProd_Type(string string){

	}

}