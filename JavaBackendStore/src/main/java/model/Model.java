package model;

public abstract class Model {
        private final int id;   
        private String name;

        public Model(String name,int id) {
            this.name = name;
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }      
}
