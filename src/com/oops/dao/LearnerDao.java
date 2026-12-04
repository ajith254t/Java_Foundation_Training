package com.oops.dao;
import com.oops.entity.Learner;
import java.util.*;
public abstract class LearnerDao{
public abstract Learner getLearnerDetailsByUsername(String username);
   public abstract List<?> allCoursesEnrolledByLearner(long learnerId);

   public long countCoursesEnrolled(long learnerId){
       IO.println("countCoursesEnrolled logic goes here..");
       return 2;

    
   }
}
