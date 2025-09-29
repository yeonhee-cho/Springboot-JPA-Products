package com.example.demoTESTproject.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity

public class Products {
    @Id // SQL primary key를 나타내는 어노테이션 -> 내부에 @Column 이 존재해서 생략 가능
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCUREMENT 번호 자동 생성 순번
    private int product_id;

    @Column(nullable = false) // 중복 불가, 소괄호 내부에 제약조건을 설정할 수 있다.
    private String product_name;

    @Column(nullable = false) // 만약 SQL에 작성한 컬럼명과 변수이름이 다를 경우 name="컬럼명" 옵션 추가할 수 있다.
    private String category;

    @Column(nullable = false) // 중복 불가
    private String price;

    @Column(nullable = false) // 중복 불가
    private int stock_quantity;

    @Column(nullable = false) // 중복 불가
    private String supplier;
}
