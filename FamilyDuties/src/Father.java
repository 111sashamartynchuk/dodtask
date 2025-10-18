class Father extends FamilyMember {
    public Father(String name) {
        super(name);
    }
    public boolean canHandle(Task task) {
        return task instanceof Cleaning || task instanceof KidsEducation;
    }
}
