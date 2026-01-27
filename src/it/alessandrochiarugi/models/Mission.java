package it.alessandrochiarugi.models;

public class Mission {
	private int id;
	private String name;
	
	//Constructor
	public Mission(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	//Getters and setters
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	//To string
	@Override
	public String toString() {
		return "Mission [id=" + id + ", name=" + name + "]";
	}
	
}
