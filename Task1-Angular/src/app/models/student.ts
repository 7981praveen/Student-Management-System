export interface StudentInput {
  fullName: string;
  email: string;
  course: string;
  age: number;
}
export interface Student extends StudentInput {
  id: number;
}
