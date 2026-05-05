Phân tích
1 Input/ Output
Input: withdrawAmount (long)
- không được để trống
- > 0
- là bội số của 10.000

Output:
-200 => false
12000 => false

2 Giải pháp
Dùng custom annotation (@MultipleOfTenThousand)
@NotNull

3 Logic trong validator
public boolean isValid(Long value, ConstraintValidatorContext context) {
if(value==null){
return true;
=> trả về true vì null đc xử lý bởi @NotNull
}
if(value<0){
return false;

        }
        return value%10000==0;
    }