class Mother extends FamilyMember {
    public Mother(String name) {
        super(name);
    }
    public boolean canHandle(Task task) {
        return task instanceof Cooking || task instanceof KidsEducation;
    }
}
