class Singer {

    String singerNames[] = new String[10];
    int index;

    public boolean addSinger(String singerName) {
        System.out.println("invoked addSinger");
        boolean isAdded = false;

        if (index < singerNames.length) {

            if (singerName != null && !singerName.isEmpty()) {
                singerNames[index++] = singerName;
                isAdded = true;
                System.out.println("Singer added");
            } else {
                System.out.println("Invalid singer name");
            }

        } else {
            System.out.println("Storage full, try later...");
        }

        return isAdded;
    }

    public void getSingers() {
        System.out.println("invoked getSingers");
        for (String singer : singerNames) {
            System.out.println(singer);
        }
    }

    public String getSingerByName(String singerName) {
        String name = null;

        for (String singer : singerNames) {
            if (singer != null && singer.equals(singerName)) {
                name = singer;
                break;
            }
        }

        if (name == null) {
            System.out.println(singerName + " not found");
        }

        return name;
    }

    public boolean updateSinger(String oldName, String newName) {
        System.out.println("invoked updateSinger");
        boolean isUpdated = false;

        for (int i = 0; i < singerNames.length; i++) {
            if (singerNames[i] != null && singerNames[i].equals(oldName)) {
                singerNames[i] = newName;
                isUpdated = true;
                break;
            }
        }

        if (!isUpdated) {
            System.out.println(oldName + " not found");
        }

        return isUpdated;
    }

    public boolean deleteSinger(String singerName) {
        System.out.println("invoked deleteSinger");
        boolean isDeleted = false;

        for (int i = 0; i < singerNames.length; i++) {
            if (singerNames[i] != null && singerNames[i].equals(singerName)) {
                singerNames[i] = null;
                isDeleted = true;
                break;
            }
        }

        if (!isDeleted) {
            System.out.println(singerName + " not deleted");
        }

        return isDeleted;
    }
}