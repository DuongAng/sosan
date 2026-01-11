import {Dayjs} from "dayjs";

export interface RowData {
    id: number;
    name: string;
    coordinates: Coordinates;
    creationDate: Date;
    eyeColor: Color;
    hairColor: Color;
    location: Location;
    height: number;
    birthday : Dayjs;
    nationality: Country;
    createdBy: number;
}

export enum Color {

    GREEN = 'GREEN',
    BLUE = 'BLUE',
    BROWN = 'BROWN'

}

export enum Country {

    FRANCE = 'FRANCE',
    VATICAN = 'VATICAN',
    JAPAN = 'JAPAN'

}

export interface Coordinates {
    id: number;
    x: number;
    y: number;
}

export interface Location {
    id: number;
    x: number;
    y: number;
    z: number;
    name: string;
}



export enum AccessRights {
    USER = 'USER',
    ADMIN = 'ADMIN'
}

export interface RegisterData {
    username: string;
    password: string;
    roles: AccessRights[]
}

export interface importHistoryData {
    id: number,
    status: string
    userId: number,
    objectsCount: number,
    fileName: string
}