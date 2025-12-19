package com.internship.dao;

import com.internship.model.InternshipApplication;
import java.util.List;

public interface InternshipDAO {

    void addApplication(InternshipApplication app);

    List<InternshipApplication> getAllApplications();

    void updateApplication(InternshipApplication app);

    void deleteApplication(int id);
}
