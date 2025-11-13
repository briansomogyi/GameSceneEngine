package game;

public class Building extends AbstractGameObject {
    private final String materials;

    private Building(Position position, Size size, String description, String materials) {
        super(position, size, description);
        this.materials = materials;
    }

    @Override
    public void render() {
        System.out.printf("Building: %s (%s) at %s, Size: %s%n", getDescription(), getMaterials(), getPosition(), getSize());
    }

    public String getMaterials() {
        return materials;
    }

    public static class BuildingBuilder {
        private Position position;
        private Size size;
        private String description = "Standard Building";
        private String materials = "Undefined";

        public BuildingBuilder position(Position position) {
            this.position = position;
            return this;
        }

        public BuildingBuilder size(Size size) {
            this.size = size;
            return this;
        }

        public BuildingBuilder description(String description) {
            this.description = description;
            return this;
        }

        public BuildingBuilder materials(String materials) {
            this.materials = materials;
            return this;
        }

        public Building build() {
            return new Building(position, size, description, materials);
        }
    }
}