class CropThreeExecutor {
    public static void main(String[] args) {

        Season season = new Season();
        season.seasonId = 103;
        season.seasonName = "Zaid";
        season.duration = "March to June";

        Crop crop = new Crop(3, "Maize", "Cereal Crop", season);

        crop.getCropDetails();
    }
}