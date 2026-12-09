/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p10.siperpus.dao;

/**
* Kegagalan saat membaca atau menyimpan data, misalnya MySQL mati atau query salah.
* Dibuat unchecked agar interface DAO tidak bergantung pada SQLException milik JDBC.
*/
public class DataAksesException extends RuntimeException {
    
    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}