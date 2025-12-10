package org.example;

import com.google.gson.annotations.SerializedName;
import org.example.Enum.StudyProfile;
//import javax.xml.bind.annotation.XmlAccessorType;
//import javax.xml.bind.annotation.XmlAccessType;
//import javax.xml.bind.annotation.XmlElement;
//import javax.xml.bind.annotation.XmlTransient;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlTransient;

@XmlAccessorType(XmlAccessType.FIELD)
public class University {
@SerializedName("universityId")
@XmlElement(name = "universityId")
    String id;
@SerializedName("universityName")
@XmlElement(name = "universityName")
    String fullName;
@SerializedName("universityShortName")
@XmlTransient
    String shortName;
@SerializedName("foundation")
@XmlTransient
    int yearOfFoundation;
@SerializedName("profile")
@XmlElement(name = "universityProfile")
StudyProfile mainProfile;

    public University() {
    }

    public University(String id, String fullName, String shortName, int yearOfFoundation, StudyProfile mainProfile) {
        this.id = id;
        this.fullName = fullName;
        this.shortName = shortName;
        this.yearOfFoundation = yearOfFoundation;
        this.mainProfile = mainProfile;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getShortName() {
        return shortName;
    }

    public int getYearOfFoundation() {
        return yearOfFoundation;
    }

    public StudyProfile getMainProfile() {
        return mainProfile;
    }

    public University setId(String id) {
        this.id = id;
        return this;
    }

    public University setFullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    public University setShortName(String shortName) {
        this.shortName = shortName;
        return this;
    }

    public University setYearOfFoundation(int yearOfFoundation) {
        this.yearOfFoundation = yearOfFoundation;
        return this;
    }

    public University setMainProfile(StudyProfile mainProfile) {
        this.mainProfile = mainProfile;
        return this;
    }

    @Override
    public String toString() {
        return "University {" +
                "id = '" + id + '\'' +
                ", fullName = '" + fullName + '\'' +
                ", shortName = '" + shortName + '\'' +
                ", yearOfFoundation = " + yearOfFoundation +
                ", mainProfile = " + mainProfile +
                '}';
    }
}
