# Bài 1 - Lọc sản phẩm theo giá

## Phần 1 - Phân tích logic

Method cũ:

```java
List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);
```

Sai sót 1: dùng `PriceLessThan`, nghĩa là giá phải nhỏ hơn `maxPrice`. Quy tắc nghiệp vụ yêu cầu giá nhỏ hơn hoặc bằng mức khách nhập, nên sản phẩm có giá đúng bằng `maxPrice` bị loại sai.

Sai sót 2: thiếu điều kiện `stockQuantity > 0`. Vì vậy sản phẩm đã hết hàng vẫn xuất hiện trong kết quả.

Test case chứng minh:

| name | category | price | stockQuantity | Kỳ vọng |
| --- | --- | ---: | ---: | --- |
| phone-under-limit | PHONE | 9.000.000 | 0 | Không trả về vì hết hàng |
| phone-at-limit | PHONE | 10.000.000 | 5 | Phải trả về |
| phone-over-limit | PHONE | 10.000.001 | 3 | Không trả về vì vượt giá |
| laptop-at-limit | LAPTOP | 10.000.000 | 8 | Không trả về vì sai danh mục |

Với code cũ, `phone-under-limit` bị trả về sai, còn `phone-at-limit` bị loại sai.

## Phần 2 - Method đúng

```java
List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
        String category,
        Double maxPrice,
        Integer minStockQuantity
);
```

Service gọi method trên với `minStockQuantity = 0`, tương đương điều kiện `stockQuantity > 0`.
