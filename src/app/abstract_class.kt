//abstract class: declared with the key words abstract
// we can't create object from abstract class
// it is mailny used as base class that provides a template for its subclass
// for understanding---> jahan per bhi abstract ayga waha per override kaly open no need otherwise needed
package app

abstract class abstract_class {
   var os="window";
   open fun operatingSystem(){
        println("what is the name of the operating system of your device");
        var ope=readLine()!!;
        println("the operating system of my device is $ope");
    }
}