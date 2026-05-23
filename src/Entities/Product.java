package Entities;

public class Product {
	
	private Long id;
	private String name;
	private Double price;
	private String description;
	private String urlImage;
	
	

	public Product(Long id, String name, Double price, String description, String urlImage) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.description = description;
		this.urlImage = urlImage;
	}

	public Product() {
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public Double getPrice() {
		return price;
	}
	
	public void setPrice(Double price) {
		this.price = price;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getUrlImage() {
		return urlImage;
	}
	
	public void setUrlImage(String urlImage) {
		this.urlImage = urlImage;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + ", description=" + description
				+ ", urlImage=" + urlImage + ", getId()=" + getId() + ", getName()=" 
				+ getName() + ", getPrice()="
				+ getPrice() + ", getDescription()=" 
				+ getDescription() + ", getUrlImage()=" + getUrlImage()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	
	
	
	

}