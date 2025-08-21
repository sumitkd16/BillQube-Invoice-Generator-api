package com.skd.invoicegenapi.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Builder;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection= "users")
@Builder
public class User {

    @Id
    private String id;
    private String clerkId;
    private String email;
    private String firstName;
    private String lastName;
    private String photoUrl;

    @CreatedDate
    private Instant createdAt;
}
