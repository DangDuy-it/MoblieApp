package com.example.demolistviewnangcao;

public class City {
    private String NameCity;
    private int Hinh;

    private String linkWiki;

    public City(String nameCity, int hinh, String linkWiki){
        this.NameCity = nameCity;
        this.Hinh = hinh;
        this.linkWiki = linkWiki;
    }
    public String getNameCity(){
        return NameCity;
    }
    public int getHinh(){
        return Hinh;
    }
    public String getLinkWiki(){
        return linkWiki;
    }
    public void setNameCity(String nameCity){
        NameCity = nameCity;
    }
    public void setHinh(int hinh){
        Hinh = hinh;
    }
    public void setLinkWiki(String linkWiki){
        this.linkWiki = linkWiki;
    }


}
