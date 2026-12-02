package com.substring.easybuy.products.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {
    private Long id;

    @NotBlank(message = "title is required")
    private String title;
    //private List<ProductDto> products;

    /* Removing this because, when we get any output from Postman for Product,
     The output is like :
     "{
            "id": "0c71089b-7052-4272-a0e6-d7fd1b4b474c",
            "title": "1st Product",
            "shortDesc": "2",
            "longDesc": "2",
            "price": 1111.0,
            "discount": 11,
            "live": true,
            "productImages": [],
            "categories": [
                {
                    "id": 3,
                    "title": "Limited Edition 1.0",
                    "products": []
                }
            ],
            "reviews": [
                {
                    "id": 3,
                    "title": "All is well",
                    "comment": "Unexpected!",
                    "rating": 5,
                    "product": null
                }
            ],
            "createdAt": "2026-11-18T22:34:26.206Z",
            "updatedAt": "2026-11-18T22:34:26.206Z"
        }"

        We can see inside Product there is already Categories, and also inside categories there are products,
        it creates a infinite loop of data.
     */
}
