class IndependentChild extends FamilyMember {
    public IndependentChild(String name) {
        super(name);
    }
    public boolean canHandle(Task task) {
        return task instanceof Cleaning;
    }
}
