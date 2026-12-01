package edu.monmouth.owner;

public class Owner {
    private String name;
    private int yearOfBirth;

    public Owner(String name, int yearOfBirth) throws OwnerException {
        this.setName(name);
        this.setYearOfBirth(yearOfBirth);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws OwnerException {
        if (name == null) throw new OwnerException("Name cannot be null");
        this.name = name;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }

    public void setYearOfBirth(int yearOfBirth) throws OwnerException {
        if (yearOfBirth < 1000) throw new OwnerException("Year of birth is too small");
        this.yearOfBirth = yearOfBirth;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Owner)) {
            return false;
        }
        Owner otherOwner = (Owner) obj;
        return (this.name.equals(otherOwner.name) && this.yearOfBirth == otherOwner.yearOfBirth);
    }

    @Override
    public int hashCode() {
        return (this.name.hashCode() + yearOfBirth) * 31;
    }

    @Override
    public String toString() {
        return "Owner(name=" + name + ", yearOfBirth=" + yearOfBirth + ")";
    }
}
