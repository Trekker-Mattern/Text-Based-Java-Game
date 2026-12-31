package com.textbasedgame.items;

public abstract class item {
    private int itemPrice;
    private String name;
    protected String classofItem;
    private String description;
    
    public item(){
        classofItem = this.getClass().getName();
    }
    public void setName(String name){
        this.name = name;
    }
    /**
     * @return String name of item - For use instead of toString() as toString() can be used to show information about the item in a more detailed manner
     */
    public String getItemName(){
        return name;
    }
    public int getPrice(){
        return itemPrice;
    }
    public void setPrice(int x){
        itemPrice = x;
    }
    @Override
    public String toString() {
        return name;
    }
    //protected abstract void setClass(Class<? extends item> clazz);
    public String getClassofItem(){
        return classofItem;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String desc){
        description = desc;
    }

    //Be careful with this use
    public void Use(){}
    public abstract void printInfo();

    /*
    * @returns true if the two items are approximately equal, false otherwise
    * names, prices, and class of item must be equal for this to return true
    */
    public boolean equals(item i){
        if(i.itemPrice == this.itemPrice && this.name.equals(i.name) && this.classofItem.equals(i.classofItem)){
            return true;
        }
        return false;
    }


}
