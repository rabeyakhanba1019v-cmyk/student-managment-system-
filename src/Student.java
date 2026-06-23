class Student {
    private int id;
    private String name;
    private String password;
    private String program;
    private int batch;
    private double cgpa;

    // Getters and Setters
    public int getId()
    { return id; }

    public void setId(int id)
    { this.id = id; }

    public String getName()
    { return name; }

    public void setName(String name)
    { this.name = name; }

    public String getPassword()
    { return null; }

    public void setPassword(String password)
    { this.password = password; }

    public String getProgram()
    { return program; }

    public void setProgram(String program)
    { this.program = program; }

    public int getBatch()
    { return batch; }

    public void setBatch(int batch)
    { this.batch = batch; }

    public double getCgpa()
    { return cgpa; }

    public void setCgpa(double cgpa)
    { this.cgpa = cgpa; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Program: " + program + ", Batch: " + batch + ", CGPA: " + cgpa;
    }
}