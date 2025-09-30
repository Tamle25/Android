import kotlin.math.abs

class PhanSo(var tu: Int = 1, var mau: Int = 1) {

    // Nhập phân số từ bàn phím
    fun nhap() {
        while (true) {
            print("Nhập tử số: ")
            tu = readln().toInt()
            print("Nhập mẫu số: ")
            mau = readln().toInt()
            if (mau != 0) break
            println("Mẫu số phải khác 0. Vui lòng nhập lại!")
        }
    }

    // In phân số
    fun xuat() {
        println("$tu/$mau")
    }

    // Rút gọn phân số
    fun toiGian() {
        val ucln = gcd(abs(tu), abs(mau))
        tu /= ucln
        mau /= ucln
        // đảm bảo mẫu số dương
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    // So sánh với phân số khác
    fun soSanh(ps: PhanSo): Int {
        val left = tu * ps.mau
        val right = ps.tu * mau
        return when {
            left < right -> -1
            left > right -> 1
            else -> 0
        }
    }

    // Tính tổng với phân số khác
    fun cong(ps: PhanSo): PhanSo {
        val tuMoi = tu * ps.mau + ps.tu * mau
        val mauMoi = mau * ps.mau
        val kq = PhanSo(tuMoi, mauMoi)
        kq.toiGian()
        return kq
    }

    companion object {
        fun gcd(a: Int, b: Int): Int {
            return if (b == 0) a else gcd(b, a % b)
        }
    }
}

fun main() {
    print("Nhập số lượng phân số: ")
    val n = readln().toInt()
    val arr = Array(n) { PhanSo() }

    // Nhập mảng
    for (i in arr.indices) {
        println("Nhập phân số thứ ${i + 1}:")
        arr[i].nhap()
    }

    println("\nMảng phân số vừa nhập:")
    arr.forEach { it.xuat() }

    println("\nMảng sau khi tối giản:")
    arr.forEach {
        it.toiGian()
        it.xuat()
    }

    // Tính tổng các phân số
    var tong = PhanSo(0, 1)
    for (ps in arr) {
        tong = tong.cong(ps)
    }
    println("\nTổng các phân số: ")
    tong.xuat()

    // Tìm phân số lớn nhất
    var maxPS = arr[0]
    for (ps in arr) {
        if (ps.soSanh(maxPS) == 1) {
            maxPS = ps
        }
    }
    println("\nPhân số lớn nhất: ")
    maxPS.xuat()

    // Sắp xếp giảm dần
    arr.sortWith { a, b -> b.soSanh(a) }
    println("\nMảng sau khi sắp xếp giảm dần:")
    arr.forEach { it.xuat() }
}
