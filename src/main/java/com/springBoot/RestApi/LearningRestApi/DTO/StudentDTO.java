package com.springBoot.RestApi.LearningRestApi.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO
{
    private long id;
    private String name;
    private String email;

    // make constructor
//    public StudentDTO(long id,String name,String email)
//    {
//        this.id = id;
//        this.name =name;
//        this.email = email;
//    }
//    public long getId()
//    {
//        return id;
//    }
//    public String getName()
//    {
//        return name;
//    }
//    public String getEmail()
//    {
//        return email;
//    }
//    // Setters
//    public void  setId(long id)
//    {
//         this.id = id;
//    }
//    public void setName(String name)
//    {
//        this.name = name;
//    }
//    public void setEmail(String email)
//    {
//        this.email=email;
//    }
}

